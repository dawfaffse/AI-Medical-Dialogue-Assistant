package com.atguiau.java.ai.langchain4j.service.impl;

import com.atguiau.java.ai.langchain4j.entity.Appointment;
import com.atguiau.java.ai.langchain4j.mapper.AoppotinMapper;
import com.atguiau.java.ai.langchain4j.service.AppointmentService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class implAppointmentService extends ServiceImpl<AoppotinMapper,Appointment> implements AppointmentService {
    @Override
    public Appointment getOne(Appointment appointment) {
        LambdaQueryWrapper<Appointment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Appointment::getUsername,appointment.getUsername());
        queryWrapper.eq(Appointment::getIdCard,appointment.getIdCard());
        queryWrapper.eq(Appointment::getDepartment,appointment.getDepartment());
        queryWrapper.eq(Appointment::getDate,appointment.getDate());
        queryWrapper.eq(Appointment::getTime,appointment.getTime());


        Appointment appointment1 = baseMapper.selectOne(queryWrapper);
        return appointment1;










    }
}
