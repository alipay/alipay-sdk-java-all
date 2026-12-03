package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.domain.OperateObject;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.trade.subscription.enable.close response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-26 10:53:03
 */
public class AlipayTradeSubscriptionEnableCloseResponse extends AlipayResponse {

	private static final long serialVersionUID = 3413652245529918954L;

	/** 
	 * 申请关闭时间
	 */
	@ApiField("apply_close_time")
	private String applyCloseTime;

	/** 
	 * 开通申请接口返回的申请 ID。与out_request_no二选一。
	 */
	@ApiField("apply_id")
	private String applyId;

	/** 
	 * 申请状态
	 */
	@ApiField("apply_status")
	private String applyStatus;

	/** 
	 * 操作对象
	 */
	@ApiField("operate_object")
	private OperateObject operateObject;

	/** 
	 * 操作类型
	 */
	@ApiField("operate_type")
	private String operateType;

	/** 
	 * 申请的业务单号
	 */
	@ApiField("out_request_no")
	private String outRequestNo;

	public void setApplyCloseTime(String applyCloseTime) {
		this.applyCloseTime = applyCloseTime;
	}
	public String getApplyCloseTime( ) {
		return this.applyCloseTime;
	}

	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}
	public String getApplyId( ) {
		return this.applyId;
	}

	public void setApplyStatus(String applyStatus) {
		this.applyStatus = applyStatus;
	}
	public String getApplyStatus( ) {
		return this.applyStatus;
	}

	public void setOperateObject(OperateObject operateObject) {
		this.operateObject = operateObject;
	}
	public OperateObject getOperateObject( ) {
		return this.operateObject;
	}

	public void setOperateType(String operateType) {
		this.operateType = operateType;
	}
	public String getOperateType( ) {
		return this.operateType;
	}

	public void setOutRequestNo(String outRequestNo) {
		this.outRequestNo = outRequestNo;
	}
	public String getOutRequestNo( ) {
		return this.outRequestNo;
	}

}
