package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 更换宿舍
 *
 * @author auto create
 * @since 1.0, 2026-11-12 14:57:58
 */
public class AlipayCommerceEducateRosterDormitoryTransferModel extends AlipayObject {

	private static final long serialVersionUID = 7174329537362359828L;

	/**
	 * 学生学号
	 */
	@ApiField("employee_no")
	private String employeeNo;

	/**
	 * 学校表示
	 */
	@ApiField("inst_id")
	private String instId;

	/**
	 * 操作人openapi
	 */
	@ApiField("open_id")
	private String openId;

	/**
	 * 目标寝室外部编号
	 */
	@ApiField("place_out_biz_no")
	private String placeOutBizNo;

	/**
	 * 原寝室外部编号
	 */
	@ApiField("pre_place_out_biz_no")
	private String prePlaceOutBizNo;

	/**
	 * 操作人uid
	 */
	@ApiField("uid")
	private String uid;

	public String getEmployeeNo() {
		return this.employeeNo;
	}
	public void setEmployeeNo(String employeeNo) {
		this.employeeNo = employeeNo;
	}

	public String getInstId() {
		return this.instId;
	}
	public void setInstId(String instId) {
		this.instId = instId;
	}

	public String getOpenId() {
		return this.openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getPlaceOutBizNo() {
		return this.placeOutBizNo;
	}
	public void setPlaceOutBizNo(String placeOutBizNo) {
		this.placeOutBizNo = placeOutBizNo;
	}

	public String getPrePlaceOutBizNo() {
		return this.prePlaceOutBizNo;
	}
	public void setPrePlaceOutBizNo(String prePlaceOutBizNo) {
		this.prePlaceOutBizNo = prePlaceOutBizNo;
	}

	public String getUid() {
		return this.uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}

}
