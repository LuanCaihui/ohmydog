package com.petblog.Service;

import com.petblog.dao.UserDAO;
import com.petblog.dao.impl.UserDAOImpl;
import com.petblog.model.User;
import java.sql.SQLException;
import java.util.List;

public class UserService extends BaseService {

    private UserDAO userDAO = new UserDAOImpl();

    /**
     * 根据用户ID获取用户信息
     */
    public User getUserById(Integer userId) {
        try {
            return userDAO.selectById(userId);
        } catch (SQLException e) {
            return handleException(e, "根据ID查询用户信息", null);
        }
    }
    /**
 * 创建用户
 */
public User createUser(User user) {
    try {
        int userId = userDAO.insert(user);
        if (userId > 0) {
            return userDAO.selectById(userId);
        }
        return null;
    } catch (SQLException e) {
        return handleException(e, "创建用户", null);
    }
}

/**
 * 更新用户信息
 */
public User updateUser(User user) {
    try {
        int result = userDAO.updateBaseInfo(user);
        if (result > 0) {
            return userDAO.selectById(user.getUserId());
        }
        return null;
    } catch (SQLException e) {
        return handleException(e, "更新用户信息", null);
    }
}

/**
 * 删除用户（逻辑删除）
 */
public boolean deleteUser(Integer userId) {
    try {
        int result = userDAO.deleteLogical(userId);
        return result > 0;
    } catch (Exception e) {  // 改为捕获通用异常
        handleException(new SQLException(e), "删除用户");  // 将Exception包装为SQLException
        return false;
    }
}


    /**
     * 根据用户名获取用户信息
     */
    public User getUserByUsername(String username) {
        try {
            return userDAO.selectByUsername(username);
        } catch (SQLException e) {
            return handleException(e, "根据用户名查询用户信息", null);
        }
    }

    /**
     * 根据手机号获取用户信息
     */
    public User getUserByPhone(String phone) {
        try {
            return userDAO.selectByPhone(phone);
        } catch (SQLException e) {
            return handleException(e, "根据手机号查询用户信息", null);
        }
    }

    /**
     * 根据邮箱获取用户信息
     */
    public User getUserByEmail(String email) {
        try {
            return userDAO.selectByEmail(email);
        } catch (SQLException e) {
            return handleException(e, "根据邮箱查询用户信息", null);
        }
    }

    /**
     * 分页获取所有用户
     */
    public List<User> getAllUsers(int pageNum, int pageSize) {
        try {
            return userDAO.selectAll(pageNum, pageSize);
        } catch (SQLException e) {
            return handleException(e, "分页查询所有用户", null);
        }
    }
}