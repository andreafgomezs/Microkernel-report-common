package co.unicauca.microkernel.report.common.interfaces;

import co.unicauca.microkernel.report.common.entities.Appointment;

public interface IReportPlugin {
    String generateReport(Appointment appointment);
}