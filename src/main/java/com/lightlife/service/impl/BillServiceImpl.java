package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.Bill;
import com.lightlife.mapper.BillMapper;
import com.lightlife.service.BillService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BillServiceImpl extends ServiceImpl<BillMapper, Bill> implements BillService {

    @Override
    public List<Bill> getBillList(Long userId, String startDate, String endDate) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getUserId, userId);

        if (startDate != null && !startDate.isEmpty()) {
            wrapper.ge(Bill::getDate, LocalDate.parse(startDate));
        }
        if (endDate != null && !endDate.isEmpty()) {
            wrapper.le(Bill::getDate, LocalDate.parse(endDate));
        }

        wrapper.orderByDesc(Bill::getDate, Bill::getCreateTime);

        return this.list(wrapper);
    }

    @Override
    public Map<String, Object> getStatistics(Long userId, String startDate, String endDate) {
        List<Bill> bills = getBillList(userId, startDate, endDate);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for (Bill bill : bills) {
            if (bill.getType() == 1) {
                totalIncome = totalIncome.add(bill.getAmount());
            } else {
                totalExpense = totalExpense.add(bill.getAmount());
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);
        result.put("balance", totalIncome.subtract(totalExpense));

        return result;
    }

    @Override
    public List<Map<String, Object>> getMonthlyStatistics(Long userId, Integer year) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getUserId, userId);
        wrapper.ge(Bill::getDate, LocalDate.of(year, 1, 1));
        wrapper.le(Bill::getDate, LocalDate.of(year, 12, 31));
        
        List<Bill> bills = this.list(wrapper);
        
        Map<Integer, Map<String, Object>> monthlyData = new HashMap<>();
        for (int i = 1; i <= 12; i++) {
            Map<String, Object> month = new HashMap<>();
            month.put("month", i);
            month.put("income", BigDecimal.ZERO);
            month.put("expense", BigDecimal.ZERO);
            monthlyData.put(i, month);
        }
        
        for (Bill bill : bills) {
            int month = bill.getDate().getMonthValue();
            Map<String, Object> monthData = monthlyData.get(month);
            
            if (bill.getType() == 1) {
                monthData.put("income", 
                    ((BigDecimal) monthData.get("income")).add(bill.getAmount()));
            } else {
                monthData.put("expense", 
                    ((BigDecimal) monthData.get("expense")).add(bill.getAmount()));
            }
        }
        
        return new ArrayList<>(monthlyData.values());
    }

    @Override
    public void addBill(Long userId, Bill bill) {
        bill.setUserId(userId);
        this.save(bill);
    }

    @Override
    public void updateBill(Long userId, Bill bill) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getId, bill.getId())
               .eq(Bill::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("账目不存在或无权限");
        }

        this.updateById(bill);
    }

    @Override
    public void deleteBill(Long userId, Long billId) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getId, billId)
               .eq(Bill::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("账目不存在或无权限");
        }

        this.removeById(billId);
    }
}