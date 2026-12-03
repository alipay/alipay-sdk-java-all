package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-27 17:33:02
 */
public class SubsidyActivityInfo extends AlipayObject {

	private static final long serialVersionUID = 5562994571196726749L;

	/**
	 * 活动id
	 */
	@ApiField("actid")
	private String actid;

	/**
	 * 是否活跃患者
	 */
	@ApiField("activepatient")
	private String activepatient;

	/**
	 * 阿福id
	 */
	@ApiField("afu_id")
	private String afuId;

	/**
	 * 金额
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 报名时间
	 */
	@ApiField("applytime")
	private String applytime;

	/**
	 * 医生接收时间
	 */
	@ApiField("audittime")
	private String audittime;

	/**
	 * 好大夫医生id
	 */
	@ApiField("doctor_id")
	private String doctorId;

	/**
	 * 医生名
	 */
	@ApiField("doctor_name")
	private String doctorName;

	/**
	 * 结束时间
	 */
	@ApiField("endtime")
	private String endtime;

	/**
	 * 首次登录标签
	 */
	@ApiField("first_login_tag")
	private String firstLoginTag;

	/**
	 * 首次登录时间
	 */
	@ApiField("first_login_time")
	private String firstLoginTime;

	/**
	 * 是否圈选小b
	 */
	@ApiField("is_select_smallb")
	private String isSelectSmallb;

	/**
	 * 是否报道新患者
	 */
	@ApiField("newsigninpatient")
	private String newsigninpatient;

	/**
	 * 患者id
	 */
	@ApiField("patient_id")
	private String patientId;

	/**
	 * 患者名
	 */
	@ApiField("patient_name")
	private String patientName;

	/**
	 * 是否付费患者
	 */
	@ApiField("payingpatient")
	private String payingpatient;

	/**
	 * 报到单创建时间
	 */
	@ApiField("sigin_ctime")
	private String siginCtime;

	/**
	 * 报到单id
	 */
	@ApiField("signin_id")
	private String signinId;

	/**
	 * 小b唯一id
	 */
	@ApiField("smallb_id")
	private String smallbId;

	/**
	 * 医生用户id
	 */
	@ApiField("space_id")
	private String spaceId;

	public String getActid() {
		return this.actid;
	}
	public void setActid(String actid) {
		this.actid = actid;
	}

	public String getActivepatient() {
		return this.activepatient;
	}
	public void setActivepatient(String activepatient) {
		this.activepatient = activepatient;
	}

	public String getAfuId() {
		return this.afuId;
	}
	public void setAfuId(String afuId) {
		this.afuId = afuId;
	}

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getApplytime() {
		return this.applytime;
	}
	public void setApplytime(String applytime) {
		this.applytime = applytime;
	}

	public String getAudittime() {
		return this.audittime;
	}
	public void setAudittime(String audittime) {
		this.audittime = audittime;
	}

	public String getDoctorId() {
		return this.doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return this.doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getEndtime() {
		return this.endtime;
	}
	public void setEndtime(String endtime) {
		this.endtime = endtime;
	}

	public String getFirstLoginTag() {
		return this.firstLoginTag;
	}
	public void setFirstLoginTag(String firstLoginTag) {
		this.firstLoginTag = firstLoginTag;
	}

	public String getFirstLoginTime() {
		return this.firstLoginTime;
	}
	public void setFirstLoginTime(String firstLoginTime) {
		this.firstLoginTime = firstLoginTime;
	}

	public String getIsSelectSmallb() {
		return this.isSelectSmallb;
	}
	public void setIsSelectSmallb(String isSelectSmallb) {
		this.isSelectSmallb = isSelectSmallb;
	}

	public String getNewsigninpatient() {
		return this.newsigninpatient;
	}
	public void setNewsigninpatient(String newsigninpatient) {
		this.newsigninpatient = newsigninpatient;
	}

	public String getPatientId() {
		return this.patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return this.patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPayingpatient() {
		return this.payingpatient;
	}
	public void setPayingpatient(String payingpatient) {
		this.payingpatient = payingpatient;
	}

	public String getSiginCtime() {
		return this.siginCtime;
	}
	public void setSiginCtime(String siginCtime) {
		this.siginCtime = siginCtime;
	}

	public String getSigninId() {
		return this.signinId;
	}
	public void setSigninId(String signinId) {
		this.signinId = signinId;
	}

	public String getSmallbId() {
		return this.smallbId;
	}
	public void setSmallbId(String smallbId) {
		this.smallbId = smallbId;
	}

	public String getSpaceId() {
		return this.spaceId;
	}
	public void setSpaceId(String spaceId) {
		this.spaceId = spaceId;
	}

}
