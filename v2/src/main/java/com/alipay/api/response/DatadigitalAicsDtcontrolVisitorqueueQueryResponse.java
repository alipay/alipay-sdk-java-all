package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: datadigital.aics.dtcontrol.visitorqueue.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:52
 */
public class DatadigitalAicsDtcontrolVisitorqueueQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 1414622512467298265L;

	/** 
	 * 排队优化级
	 */
	@ApiField("order_position")
	private Long orderPosition;

	/** 
	 * 排队状态
	 */
	@ApiField("queue_status")
	private String queueStatus;

	/** 
	 * 坐席id
	 */
	@ApiField("seat_id")
	private String seatId;

	/** 
	 * 坐席类型
	 */
	@ApiField("seat_type")
	private String seatType;

	/** 
	 * 服务业务码
	 */
	@ApiField("service_uniq_code")
	private String serviceUniqCode;

	/** 
	 * 技能组id
	 */
	@ApiField("skill_group_id")
	private String skillGroupId;

	/** 
	 * 技能组类型
	 */
	@ApiField("skill_group_type")
	private String skillGroupType;

	public void setOrderPosition(Long orderPosition) {
		this.orderPosition = orderPosition;
	}
	public Long getOrderPosition( ) {
		return this.orderPosition;
	}

	public void setQueueStatus(String queueStatus) {
		this.queueStatus = queueStatus;
	}
	public String getQueueStatus( ) {
		return this.queueStatus;
	}

	public void setSeatId(String seatId) {
		this.seatId = seatId;
	}
	public String getSeatId( ) {
		return this.seatId;
	}

	public void setSeatType(String seatType) {
		this.seatType = seatType;
	}
	public String getSeatType( ) {
		return this.seatType;
	}

	public void setServiceUniqCode(String serviceUniqCode) {
		this.serviceUniqCode = serviceUniqCode;
	}
	public String getServiceUniqCode( ) {
		return this.serviceUniqCode;
	}

	public void setSkillGroupId(String skillGroupId) {
		this.skillGroupId = skillGroupId;
	}
	public String getSkillGroupId( ) {
		return this.skillGroupId;
	}

	public void setSkillGroupType(String skillGroupType) {
		this.skillGroupType = skillGroupType;
	}
	public String getSkillGroupType( ) {
		return this.skillGroupType;
	}

}
