package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-22 14:18:05
 */
public class BeneficiaryUserInfo extends AlipayObject {

	private static final long serialVersionUID = 5229925518451625321L;

	/**
	 * 是否设为权益使用人
	 */
	@ApiField("benefit_user")
	private Boolean benefitUser;

	/**
	 * 出生日期：yyyy-MM-dd
	 */
	@ApiField("user_birthday")
	private String userBirthday;

	/**
	 * 受益人姓名
	 */
	@ApiField("user_name")
	private String userName;

	/**
	 * 手机号
	 */
	@ApiField("user_phone_no")
	private String userPhoneNo;

	/**
	 * 与主使用人关系：1-本人、2-爸爸、3-妈妈、4-老婆、5-老公、6-儿子、7-女儿、8-哥哥、9-弟弟、10-姐姐、11-妹妹、12-爷爷、13-奶奶、14-外公、15-外婆、0-其他
	 */
	@ApiField("user_relation")
	private Long userRelation;

	/**
	 * 性别：1 男 / 0 女
	 */
	@ApiField("user_sex")
	private Long userSex;

	public Boolean getBenefitUser() {
		return this.benefitUser;
	}
	public void setBenefitUser(Boolean benefitUser) {
		this.benefitUser = benefitUser;
	}

	public String getUserBirthday() {
		return this.userBirthday;
	}
	public void setUserBirthday(String userBirthday) {
		this.userBirthday = userBirthday;
	}

	public String getUserName() {
		return this.userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPhoneNo() {
		return this.userPhoneNo;
	}
	public void setUserPhoneNo(String userPhoneNo) {
		this.userPhoneNo = userPhoneNo;
	}

	public Long getUserRelation() {
		return this.userRelation;
	}
	public void setUserRelation(Long userRelation) {
		this.userRelation = userRelation;
	}

	public Long getUserSex() {
		return this.userSex;
	}
	public void setUserSex(Long userSex) {
		this.userSex = userSex;
	}

}
