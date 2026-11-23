package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 消息推送结果查询
 *
 * @author auto create
 * @since 1.0, 2026-11-13 14:23:03
 */
public class AlipayEcoCityserviceMessageRecordQueryModel extends AlipayObject {

	private static final long serialVersionUID = 7834475946388927813L;

	/**
	 * 批量查询数据条数，根据用户场景拆分数据条数，一个用户对应一个msg对象
	 */
	@ApiField("batch_size")
	private Long batchSize;

	/**
	 * 接口查询对应的时间范围，开始时间
	 */
	@ApiField("begin_time")
	private Date beginTime;

	/**
	 * 敏感字段加密类型，目前支持md5,sm3; 值为md5时，certificate_number需传入md5值，certificate_username传入未加密值 值为sm3时，certificate_number+certificate_username均需传入sm3加密后值
	 */
	@ApiField("encrypt_type")
	private String encryptType;

	/**
	 * 接口查询对应的时间范围，截止时间
	 */
	@ApiField("end_time")
	private Date endTime;

	/**
	 * null
	 */
	@ApiListField("msg_list")
	@ApiField("eco_message_record_query")
	private List<EcoMessageRecordQuery> msgList;

	public Long getBatchSize() {
		return this.batchSize;
	}
	public void setBatchSize(Long batchSize) {
		this.batchSize = batchSize;
	}

	public Date getBeginTime() {
		return this.beginTime;
	}
	public void setBeginTime(Date beginTime) {
		this.beginTime = beginTime;
	}

	public String getEncryptType() {
		return this.encryptType;
	}
	public void setEncryptType(String encryptType) {
		this.encryptType = encryptType;
	}

	public Date getEndTime() {
		return this.endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public List<EcoMessageRecordQuery> getMsgList() {
		return this.msgList;
	}
	public void setMsgList(List<EcoMessageRecordQuery> msgList) {
		this.msgList = msgList;
	}

}
