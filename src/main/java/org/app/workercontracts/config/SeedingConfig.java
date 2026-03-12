package org.app.workercontracts.config;

import org.app.workercontracts.entities.Department;
import org.app.workercontracts.entities.HourContract;
import org.app.workercontracts.entities.Worker;
import org.app.workercontracts.entities.WorkerLevel;
import org.app.workercontracts.repository.DepartmentRepository;
import org.app.workercontracts.repository.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class SeedingConfig implements CommandLineRunner {
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private WorkerRepository workerRepository;

    @Override
    public void run(String... args) throws Exception {
        Department department = new Department("Engineering");
        department = departmentRepository.save(department);

        HourContract contract1 = new HourContract(LocalDate.of(2018, 8, 20), 50.0, 20);
        HourContract contract2 = new HourContract(LocalDate.of(2018, 8, 13), 30.0, 18);
        HourContract contract3 = new HourContract(LocalDate.of(2018, 8, 25), 80.0, 10);

        Worker worker = new Worker("John Doe", WorkerLevel.MID_LEVEL, 1200.00, department);

        worker.addContract(contract1);
        worker.addContract(contract2);
        worker.addContract(contract3);
        workerRepository.save(worker);
    }
}
