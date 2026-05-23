package com.xiaoyangtuo.o2o.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.MerchantApply;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.mapper.AdminUserMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantApplyMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeedRunner implements CommandLineRunner {

    private final UserMapper userMapper;
    private final MerchantMapper merchantMapper;
    private final MerchantApplyMapper merchantApplyMapper;
    private final AdminUserMapper adminUserMapper;

    public DataSeedRunner(UserMapper userMapper,
                          MerchantMapper merchantMapper,
                          MerchantApplyMapper merchantApplyMapper,
                          AdminUserMapper adminUserMapper) {
        this.userMapper = userMapper;
        this.merchantMapper = merchantMapper;
        this.merchantApplyMapper = merchantApplyMapper;
        this.adminUserMapper = adminUserMapper;
    }

    @Override
    public void run(String... args) {
        List<User> users = userMapper.selectList(new LambdaQueryWrapper<>());
        for (User user : users) {
            if (user.getPassword() != null && !user.getPassword().startsWith("$2")) {
                userMapper.update(null, new UpdateWrapper<User>()
                        .set("password", PasswordUtil.encode(user.getPassword()))
                        .eq("id", user.getId()));
            }
        }

        List<Merchant> merchants = merchantMapper.selectList(new LambdaQueryWrapper<>());
        for (Merchant merchant : merchants) {
            if (merchant.getPassword() != null && !merchant.getPassword().startsWith("$2")) {
                merchantMapper.update(null, new UpdateWrapper<Merchant>()
                        .set("password", PasswordUtil.encode(merchant.getPassword()))
                        .eq("id", merchant.getId()));
            }
        }

        List<MerchantApply> applications = merchantApplyMapper.selectList(new LambdaQueryWrapper<>());
        for (MerchantApply application : applications) {
            if (application.getPassword() != null && !application.getPassword().startsWith("$2")) {
                merchantApplyMapper.update(null, new UpdateWrapper<MerchantApply>()
                        .set("password", PasswordUtil.encode(application.getPassword()))
                        .eq("id", application.getId()));
            }
        }

        List<AdminUser> admins = adminUserMapper.selectList(new LambdaQueryWrapper<>());
        for (AdminUser admin : admins) {
            if (admin.getPassword() != null && !admin.getPassword().startsWith("$2")) {
                adminUserMapper.update(null, new UpdateWrapper<AdminUser>()
                        .set("password", PasswordUtil.encode(admin.getPassword()))
                        .eq("id", admin.getId()));
            }
        }
    }
}
