package com.cra.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Service;

import com.cra.dto.ReservationStatusDTO;
import com.cra.entity.ReservationStatusCommEntity;
import com.cra.repository.ReservationStatusRepository;
import com.google.gson.Gson;

@Service
public class ReservationStatusCommService {
	
	private static final Logger log = LoggerFactory.getLogger(ReservationStatusCommService.class);
	
    KafkaTemplate<String, String> kafkaTemplate;
    
   	
	private ReservationStatusRepository reservationStatusRep;
	
	 @Autowired
	    public ReservationStatusCommService(ReservationStatusRepository bookStatusCommRep,
	    		KafkaTemplate kafkaTemplate) {
	    		this.kafkaTemplate = kafkaTemplate;
	    		this.reservationStatusRep = reservationStatusRep;
	    }
	
	
	public void jobHandler() {
		log.info("in ReservationStatusCommService job handler"+System.currentTimeMillis());
		
		List<ReservationStatusCommEntity> reservationStatusList = reservationStatusRep.getReservationCommStatus();
		
		log.info("reservationStatusList size:::"+reservationStatusList.size());
		
		//submit to email-consumer
		for(ReservationStatusCommEntity reservationStatus : reservationStatusList) {
			ReservationStatusDTO statusDto = new ReservationStatusDTO();
			statusDto.setEventId(reservationStatus.getEventId());
			statusDto.setAggregateType(reservationStatus.getReservationType());
			statusDto.setAggregationId(reservationStatus.getReservationId());
			statusDto.setEventType(reservationStatus.getEventType());
			statusDto.setCreatedAt(reservationStatus.getCreatedAt());
			statusDto.setUpdatedAt(reservationStatus.getUpdatedAt());
			produceMessageToTopic(statusDto,"EMAIL-RESERVATION-STATUS");
			
		}
		
	}
	
	
	 public void produceMessageToTopic(ReservationStatusDTO message,String topic) 
			 throws MessagingException {
	        try {
	            Gson gson = new Gson();
	            String json = gson.toJson(message);
	            log.info("Sending message to " + topic + ": " + json);
	            kafkaTemplate.send(topic,"EVENT_ID::"+message.getEventId().toString(),json);
	        } catch (Exception e) {
	            e.printStackTrace();
	            log.error("Exception producing Topic message."+e.getMessage());
	            throw new MessagingException("Exception producing Topic message.",e);
	        }
	    }

}
