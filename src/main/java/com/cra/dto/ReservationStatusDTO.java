package com.cra.dto;

import java.sql.Timestamp;
import java.util.UUID;

public class ReservationStatusDTO {

	private UUID eventId;
	private String aggregateType;
	private String aggregationId;
	private String eventType;
	private Boolean processed;
	private Timestamp createdAt;
	private Timestamp updatedAt;
	
	
	
	public UUID getEventId() {
		return eventId;
	}
	public void setEventId(UUID eventId) {
		this.eventId = eventId;
	}
	public String getAggregateType() {
		return aggregateType;
	}
	public void setAggregateType(String aggregateType) {
		this.aggregateType = aggregateType;
	}
	
	
	
	public String getAggregationId() {
		return aggregationId;
	}
	public void setAggregationId(String aggregationId) {
		this.aggregationId = aggregationId;
	}
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	public Boolean getProcessed() {
		return processed;
	}
	public void setProcessed(Boolean processed) {
		this.processed = processed;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
	public Timestamp getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
		
}
