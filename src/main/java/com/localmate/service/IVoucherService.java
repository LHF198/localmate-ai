package com.localmate.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.localmate.dto.Result;
import com.localmate.entity.Voucher;

/**
 * <p>
 * 优惠券服务接口：查询店铺优惠券列表、新增普通券/秒杀券
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IVoucherService extends IService<Voucher> {

    Result queryVoucherOfShop(Long shopId);

    void addSeckillVoucher(Voucher voucher);
}
