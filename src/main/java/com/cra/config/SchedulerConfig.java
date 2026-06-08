package com.cra.config;

import javax.sql.DataSource;

import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.spi.JobFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.quartz.CronTriggerFactoryBean;
import org.springframework.scheduling.quartz.JobDetailFactoryBean;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.scheduling.quartz.SpringBeanJobFactory;

import com.cra.jobs.ReservationStatusCommJob;

@Configuration
public class SchedulerConfig {
	
	@Value("${scheduler.everyday}")
	private String dailyCron;
	
	
	
	public String getDailyCron() {
		return dailyCron;
	}

	public void setDailyCron(String dailyCron) {
		this.dailyCron = dailyCron;
	}

	
	private DataSource dataSource;
	
	@Autowired
	public SchedulerConfig(DataSource dataSource) {
		this.dataSource = dataSource;
	}
	
	@Bean
	public JobDetailFactoryBean dailyjobDetail() {
		JobDetailFactoryBean jobDetailFactory = new JobDetailFactoryBean();
		jobDetailFactory.setDescription("this job sends wishlist updates to users");
		jobDetailFactory.setName("Wishlist-Status-Comm-Job");
		jobDetailFactory.setDurability(true);
		jobDetailFactory.setJobClass(ReservationStatusCommJob.class);
		return jobDetailFactory;
	}
	
	@Bean
	public CronTriggerFactoryBean dailyCronTrigger(@Qualifier("dailyjobDetail") JobDetail jobDetail) {
		CronTriggerFactoryBean trigger = new CronTriggerFactoryBean();
		trigger.setCronExpression(dailyCron);
		trigger.setJobDetail(jobDetail);
		return trigger;
	}
	
	
	
	@Bean
	public SchedulerFactoryBean schedulerFactoryBean(JobFactory jobFactory,
			Trigger dailyCronTrigger,@Qualifier("dailyjobDetail") JobDetail dailyjobDetail) {
		
		SchedulerFactoryBean schedulerFactoryBean = new SchedulerFactoryBean();
		schedulerFactoryBean.setDataSource(dataSource);
		//schedulerFactoryBean.setConfigLocation(new ClassPathResource("./quartz.properties"));
		schedulerFactoryBean.setTriggers(dailyCronTrigger);
		schedulerFactoryBean.setJobDetails(dailyjobDetail);
		schedulerFactoryBean.setJobFactory(jobFactory);
		return schedulerFactoryBean;
	}
	
	@Bean
	public SpringBeanJobFactory springBeanJobFactory(ApplicationContext applicationContext) {
		CustomSchedulerJobFactory jobFactory = new CustomSchedulerJobFactory();
		jobFactory.setApplicationContext(applicationContext);
		return jobFactory;
	}
	
	

}
