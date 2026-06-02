package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.Bill;

import java.util.List;
import java.util.Map;

public interface BillService extends IService<Bill> {
    List<Bill> getBillList(Long userId, String startDate, String endDate);
    Map<String, Object> getStatistics(Long userId, String startDate, String endDate);
    List<Map<String, Object>> getMonthlyStatistics(Long userId, Integer year);
    void addBill(Long userId, Bill bill);
    void updateBill(Long userId, Bill bill);
    void deleteBill(Long userId, Long billId);
}