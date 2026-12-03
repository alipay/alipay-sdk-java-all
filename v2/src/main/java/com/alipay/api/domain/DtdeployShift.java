package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 排班查询
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:50
 */
public class DtdeployShift extends AlipayObject {

	private static final long serialVersionUID = 6676854911111659641L;

	/**
	 * 客服小二1088 ID 不是账户的uid
	 */
	@ApiField("nebula_user_id")
	private String nebulaUserId;

	/**
	 * 班次编号
	 */
	@ApiField("pb_code")
	private String pbCode;

	/**
	 * 班次结束时间戳（毫秒）
	 */
	@ApiField("pb_end_time")
	private String pbEndTime;

	/**
	 * 班次开始时间戳(毫秒)
	 */
	@ApiField("pb_start_time")
	private String pbStartTime;

	/**
	 * 班次类型
	 */
	@ApiField("shift_type")
	private String shiftType;

	/**
	 * 租户ID
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	public String getNebulaUserId() {
		return this.nebulaUserId;
	}
	public void setNebulaUserId(String nebulaUserId) {
		this.nebulaUserId = nebulaUserId;
	}

	public String getPbCode() {
		return this.pbCode;
	}
	public void setPbCode(String pbCode) {
		this.pbCode = pbCode;
	}

	public String getPbEndTime() {
		return this.pbEndTime;
	}
	public void setPbEndTime(String pbEndTime) {
		this.pbEndTime = pbEndTime;
	}

	public String getPbStartTime() {
		return this.pbStartTime;
	}
	public void setPbStartTime(String pbStartTime) {
		this.pbStartTime = pbStartTime;
	}

	public String getShiftType() {
		return this.shiftType;
	}
	public void setShiftType(String shiftType) {
		this.shiftType = shiftType;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

}
