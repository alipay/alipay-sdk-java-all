package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-10 14:33:04
 */
public class CareerOpenBaseBrandRecruitmentApplyInfo extends AlipayObject {

	private static final long serialVersionUID = 5684755982418594611L;

	/**
	 * 报名唯一编号，用于按报名号查询和去重。
	 */
	@ApiField("apply_id")
	private String applyId;

	/**
	 * 实际报名时间，北京时间，格式 yyyy-MM-dd HH:mm:ss，与品牌报名推送接口保持一致。
	 */
	@ApiField("apply_time")
	private Date applyTime;

	/**
	 * 候选人出生日期，格式 yyyy-MM-dd；未填写时不返回。
	 */
	@ApiField("birthdate")
	private String birthdate;

	/**
	 * 品牌活动需求单业务号，每场活动的唯一标识。
	 */
	@ApiField("biz_no")
	private String bizNo;

	/**
	 * 候选人性别：male 男、female 女、unknown 未知；未填写时不返回。
	 */
	@ApiField("gender")
	private String gender;

	/**
	 * null
	 */
	@ApiListField("lead_list")
	@ApiField("career_open_base_brand_recruitment_lead_info")
	private List<CareerOpenBaseBrandRecruitmentLeadInfo> leadList;

	/**
	 * 候选人手机号。
	 */
	@ApiField("mobile")
	private String mobile;

	/**
	 * 候选人姓名。
	 */
	@ApiField("user_name")
	private String userName;

	public String getApplyId() {
		return this.applyId;
	}
	public void setApplyId(String applyId) {
		this.applyId = applyId;
	}

	public Date getApplyTime() {
		return this.applyTime;
	}
	public void setApplyTime(Date applyTime) {
		this.applyTime = applyTime;
	}

	public String getBirthdate() {
		return this.birthdate;
	}
	public void setBirthdate(String birthdate) {
		this.birthdate = birthdate;
	}

	public String getBizNo() {
		return this.bizNo;
	}
	public void setBizNo(String bizNo) {
		this.bizNo = bizNo;
	}

	public String getGender() {
		return this.gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}

	public List<CareerOpenBaseBrandRecruitmentLeadInfo> getLeadList() {
		return this.leadList;
	}
	public void setLeadList(List<CareerOpenBaseBrandRecruitmentLeadInfo> leadList) {
		this.leadList = leadList;
	}

	public String getMobile() {
		return this.mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

}
