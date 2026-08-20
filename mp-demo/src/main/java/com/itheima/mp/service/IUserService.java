package com.itheima.mp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.mp.domain.po.User;
import com.itheima.mp.domain.vo.UserVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IUserService extends IService<User> {
    /**
     * 根据用户Id、金额扣减用户的余额
     * @param id 用户id
     * @param amount 金额
     */
    void deductBalance(Long id, Integer amount);

    /**
     * 根据用户id查询用户和地址
     * @param id 用户id
     * @return userVO
     */
    UserVO queryUserAndAddressById(Long id);

    /**
     * 根据用户id批量查询用户并返回用户的收货地址列表
     * @param ids 用户id列表
     * @return userVOS
     */
    public List<UserVO> queryUserAndAddressByIds(List<Long> ids);
}
