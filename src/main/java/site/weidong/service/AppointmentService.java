package site.weidong.service;

import com.baomidou.mybatisplus.extension.service.IService;
import site.weidong.model.Appointment;

public interface AppointmentService extends IService<Appointment> {

    Appointment getOne(Appointment appointment);
}
