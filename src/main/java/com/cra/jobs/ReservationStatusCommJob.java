package com.cra.jobs;

import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cra.service.ReservationStatusCommService;

@Component
@DisallowConcurrentExecution
public class ReservationStatusCommJob implements Job {
	
	@Autowired
	private ReservationStatusCommService reservationStatusCommService;
	
	public ReservationStatusCommJob() {
		
	}

	@Override
	public void execute(JobExecutionContext context) throws JobExecutionException {
		
		reservationStatusCommService.jobHandler();
		
	}

}
