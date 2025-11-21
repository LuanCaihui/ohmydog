// src/main/java/com/petblog/dao/impl/BlogDAOImpl.java
package com.petblog.dao.impl;

import com.petblog.dao.BaseJdbcDAO;
import com.petblog.dao.BlogDAO;
import com.petblog.model.Blog;
import com.petblog.util.SQLExceptionHandler;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BlogDAOImpl extends BaseJdbcDAO<Blog> implements BlogDAO {

    @Override
    public void insert(Blog blog) {
        String sql = "INSERT INTO blogs (user_id, blog_title, blog_content, blog_update_time, blog_create_time, is_shielded) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            insert(sql, blog.getUserId(), blog.getBlogTitle(), blog.getBlogContent(),
                  blog.getBlogUpdateTime(), blog.getBlogCreateTime(), blog.getIsShielded());
        } catch (SQLException e) {
            throw SQLExceptionHandler.handleSQLException(e, "插入博客数据");
        }
    }

    @Override
    public void update(Blog blog) {
        String sql = "UPDATE blogs SET user_id = ?, blog_title = ?, blog_content = ?, blog_update_time = ?, is_shielded = ? WHERE blog_id = ?";
        try {
            update(sql, blog.getUserId(), blog.getBlogTitle(), blog.getBlogContent(),
                  blog.getBlogUpdateTime(), blog.getIsShielded(), blog.getBlogId());
        } catch (SQLException e) {
            throw SQLExceptionHandler.handleSQLException(e, "更新博客数据");
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM blogs WHERE blog_id = ?";
        try {
            delete(sql, id);
        } catch (SQLException e) {
            throw SQLExceptionHandler.handleSQLException(e, "删除博客数据");
        }
    }

    @Override
    public Blog findById(int id) {
        String sql = "SELECT blog_id, user_id, blog_title, blog_content, blog_update_time, blog_create_time, is_shielded FROM blogs WHERE blog_id = ?";
        try {
            return queryForObject(sql, this::mapRowToBlog, id);
        } catch (SQLException e) {
            return SQLExceptionHandler.handleSQLExceptionWithDefault(e, "根据ID查询博客数据", null);
        }
    }

    @Override
    public List<Blog> findAll() {
        String sql = "SELECT blog_id, user_id, blog_title, blog_content, blog_update_time, blog_create_time, is_shielded FROM blogs";
        try {
            return queryForList(sql, this::mapRowToBlog);
        } catch (SQLException e) {
            return SQLExceptionHandler.handleSQLExceptionWithDefault(e, "查询所有博客数据", null);
        }
    }

    @Override
    public List<Blog> findByAuthorId(int authorId) {
        String sql = "SELECT blog_id, user_id, blog_title, blog_content, blog_update_time, blog_create_time, is_shielded FROM blogs WHERE user_id = ?";
        try {
            return queryForList(sql, this::mapRowToBlog, authorId);
        } catch (SQLException e) {
            return SQLExceptionHandler.handleSQLExceptionWithDefault(e, "根据作者ID查询博客数据", null);
        }
    }

    @Override
    public List<Blog> findByTopicId(int topicId) {
        String sql = "SELECT b.blog_id, b.user_id, b.blog_title, b.blog_content, b.blog_update_time, b.blog_create_time, b.is_shielded " +
                     "FROM blogs b " +
                     "JOIN blogtopic bt ON b.blog_id = bt.blog_id " +
                     "WHERE bt.topic_id = ?";
        try {
            return queryForList(sql, this::mapRowToBlog, topicId);
        } catch (SQLException e) {
            return SQLExceptionHandler.handleSQLExceptionWithDefault(e, "根据主题ID查询博客数据", null);
        }
    }

    @Override
    public List<Blog> findRecentBlogs(int limit) {
        String sql = "SELECT blog_id, user_id, blog_title, blog_content, blog_update_time, blog_create_time, is_shielded FROM blogs ORDER BY blog_create_time DESC LIMIT ?";
        try {
            return queryForList(sql, this::mapRowToBlog, limit);
        } catch (SQLException e) {
            return SQLExceptionHandler.handleSQLExceptionWithDefault(e, "查询最新博客数据", null);
        }
    }

    /**
     * 将ResultSet映射为Blog对象
     */
    private Blog mapRowToBlog(ResultSet rs) throws SQLException {
        Blog blog = new Blog();
        blog.setBlogId(rs.getInt("blog_id"));
        blog.setUserId(rs.getInt("user_id"));
        blog.setBlogTitle(rs.getString("blog_title"));
        blog.setBlogContent(rs.getString("blog_content"));
        blog.setBlogUpdateTime(rs.getDate("blog_update_time"));
        blog.setBlogCreateTime(rs.getDate("blog_create_time"));
        blog.setIsShielded(rs.getInt("is_shielded"));
        return blog;
    }
}

