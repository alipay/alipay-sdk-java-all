package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 签约状态回传
 *
 * @author auto create
 * @since 1.0, 2026-11-22 12:32:57
 */
public class AlipayCommerceMedicalHomedoctorSignstatusSyncModel extends AlipayObject {

	private static final long serialVersionUID = 2769643716697696236L;

	/**
	 * 回传动作：SIGN_PROGRESS/TERMINATE_PROGRESS/RENEW_PROGRESS/MODIFY_PROGRESS
	 */
	@ApiField("action")
	private String action;

	/**
	 * 姓名 当前字段已废弃(当前字段已废弃，可以使用sign_biz_id字段来定位每一笔单号)
	 */
	@ApiField("card_name")
	@Deprecated
	private String cardName;

	/**
	 * 证件类型 当前字段已废弃(当前字段已废弃，可以使用sign_biz_id字段来定位每一笔单号)
	 */
	@ApiField("card_no")
	@Deprecated
	private String cardNo;

	/**
	 * 证件类型，当前仅支持身份证 当前字段已废弃(当前字段已废弃，可以使用sign_biz_id字段来定位每一笔单号)
	 */
	@ApiField("cert_type")
	@Deprecated
	private String certType;

	/**
	 * 转签进度节点（action=MODIFY_PROGRESS 时必传）
	 */
	@ApiField("modify_progress_info")
	private HomedoctorModifyProgressInfoDTO modifyProgressInfo;

	/**
	 * 回传时间（机构业务发生时间，防乱序）
	 */
	@ApiField("notify_time")
	private String notifyTime;

	/**
	 * 操作流水号（同状态多次合法变化时必传，幂等键组成部分）
	 */
	@ApiField("opt_serial_no")
	private String optSerialNo;

	/**
	 * 转签进度节点（action=MODIFY_PROGRESS 时必传）
	 */
	@ApiField("renew_progress_info")
	private HomedoctorRenewProgressInfoDTO renewProgressInfo;

	/**
	 * ISV 受理单号（主定位键）
	 */
	@ApiField("sign_biz_id")
	private String signBizId;

	/**
	 * 签约进度节点（action=SIGN_PROGRESS 时必传）
	 */
	@ApiField("sign_progress_info")
	private HomedoctorSignProgressInfoDTO signProgressInfo;

	/**
	 * 目标状态（见状态流转矩阵）
	 */
	@ApiField("status")
	private String status;

	/**
	 * 解约进度节点（action=TERMINATE_PROGRESS 时必传）
	 */
	@ApiField("terminate_progress_info")
	private HomedoctorTerminateProgressInfoDTO terminateProgressInfo;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getCardName() {
		return this.cardName;
	}
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	public String getCardNo() {
		return this.cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getCertType() {
		return this.certType;
	}
	public void setCertType(String certType) {
		this.certType = certType;
	}

	public HomedoctorModifyProgressInfoDTO getModifyProgressInfo() {
		return this.modifyProgressInfo;
	}
	public void setModifyProgressInfo(HomedoctorModifyProgressInfoDTO modifyProgressInfo) {
		this.modifyProgressInfo = modifyProgressInfo;
	}

	public String getNotifyTime() {
		return this.notifyTime;
	}
	public void setNotifyTime(String notifyTime) {
		this.notifyTime = notifyTime;
	}

	public String getOptSerialNo() {
		return this.optSerialNo;
	}
	public void setOptSerialNo(String optSerialNo) {
		this.optSerialNo = optSerialNo;
	}

	public HomedoctorRenewProgressInfoDTO getRenewProgressInfo() {
		return this.renewProgressInfo;
	}
	public void setRenewProgressInfo(HomedoctorRenewProgressInfoDTO renewProgressInfo) {
		this.renewProgressInfo = renewProgressInfo;
	}

	public String getSignBizId() {
		return this.signBizId;
	}
	public void setSignBizId(String signBizId) {
		this.signBizId = signBizId;
	}

	public HomedoctorSignProgressInfoDTO getSignProgressInfo() {
		return this.signProgressInfo;
	}
	public void setSignProgressInfo(HomedoctorSignProgressInfoDTO signProgressInfo) {
		this.signProgressInfo = signProgressInfo;
	}

	public String getStatus() {
		return this.status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public HomedoctorTerminateProgressInfoDTO getTerminateProgressInfo() {
		return this.terminateProgressInfo;
	}
	public void setTerminateProgressInfo(HomedoctorTerminateProgressInfoDTO terminateProgressInfo) {
		this.terminateProgressInfo = terminateProgressInfo;
	}

}
