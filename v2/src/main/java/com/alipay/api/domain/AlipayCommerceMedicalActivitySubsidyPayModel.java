package com.alipay.api.domain;

import java.util.Date;
import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 医疗健康营销活动海豚实时发奖接口
 *
 * @author auto create
 * @since 1.0, 2026-11-27 17:28:02
 */
public class AlipayCommerceMedicalActivitySubsidyPayModel extends AlipayObject {

	private static final long serialVersionUID = 5342433789428261374L;

	/**
	 * 账户id
	 */
	@ApiField("account_open_id")
	private String accountOpenId;

	/**
	 * 金额，单位元
	 */
	@ApiField("amount")
	private String amount;

	/**
	 * 业务时间
	 */
	@ApiField("biz_time")
	private Date bizTime;

	/**
	 * 活动id
	 */
	@ApiField("camp_id")
	private String campId;

	/**
	 * null
	 */
	@ApiListField("candidate_prize_ids")
	@ApiField("string")
	private List<String> candidatePrizeIds;

	/**
	 * 用户登录账号名：邮箱或手机号。已知支付宝账号的活动触发调用中，user_id与login_id至少有一个非空，都非空时，以user_id为准。
	 */
	@ApiField("login_id")
	private String loginId;

	/**
	 * 外部业务号，幂等使用。如果不填则使用随机...
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 奖品id
	 */
	@ApiField("prize_id")
	private String prizeId;

	/**
	 * 是否重试活动触发请求
	 */
	@ApiField("retry_flag")
	private Boolean retryFlag;

	/**
	 * 触发来源，系统名
	 */
	@ApiField("source")
	private String source;

	/**
	 * 账户id
	 */
	@ApiField("user_id")
	private String userId;

	public String getAccountOpenId() {
		return this.accountOpenId;
	}
	public void setAccountOpenId(String accountOpenId) {
		this.accountOpenId = accountOpenId;
	}

	public String getAmount() {
		return this.amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}

	public Date getBizTime() {
		return this.bizTime;
	}
	public void setBizTime(Date bizTime) {
		this.bizTime = bizTime;
	}

	public String getCampId() {
		return this.campId;
	}
	public void setCampId(String campId) {
		this.campId = campId;
	}

	public List<String> getCandidatePrizeIds() {
		return this.candidatePrizeIds;
	}
	public void setCandidatePrizeIds(List<String> candidatePrizeIds) {
		this.candidatePrizeIds = candidatePrizeIds;
	}

	public String getLoginId() {
		return this.loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getPrizeId() {
		return this.prizeId;
	}
	public void setPrizeId(String prizeId) {
		this.prizeId = prizeId;
	}

	public Boolean getRetryFlag() {
		return this.retryFlag;
	}
	public void setRetryFlag(Boolean retryFlag) {
		this.retryFlag = retryFlag;
	}

	public String getSource() {
		return this.source;
	}
	public void setSource(String source) {
		this.source = source;
	}

	public String getUserId() {
		return this.userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}

}
