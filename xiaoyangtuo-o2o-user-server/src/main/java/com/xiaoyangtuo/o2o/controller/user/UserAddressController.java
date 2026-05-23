package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.AddressDTO;
import com.xiaoyangtuo.o2o.service.UserAddressService;
import com.xiaoyangtuo.o2o.vo.AddressVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/address")
public class UserAddressController {

    private final UserAddressService userAddressService;

    public UserAddressController(UserAddressService userAddressService) {
        this.userAddressService = userAddressService;
    }

    @GetMapping
    public Result<List<AddressVO>> list() {
        return Result.success(userAddressService.list());
    }

    @PostMapping
    public Result<List<AddressVO>> create(@Valid @RequestBody AddressDTO dto) {
        return Result.success(userAddressService.save(dto));
    }

    @PutMapping("/{id}")
    public Result<List<AddressVO>> update(@PathVariable Long id, @Valid @RequestBody AddressDTO dto) {
        return Result.success(userAddressService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Result<List<AddressVO>> delete(@PathVariable Long id) {
        return Result.success(userAddressService.delete(id));
    }

    @PutMapping("/{id}/default")
    public Result<List<AddressVO>> setDefault(@PathVariable Long id) {
        return Result.success(userAddressService.setDefault(id));
    }
}
