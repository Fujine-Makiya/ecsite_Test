package jp.co.sss.cytech.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.sss.cytech.model.User;

@Mapper
public interface UserMapper {

    User findByEmail(String email);

    void insert(User user);

    void update(User user);
}