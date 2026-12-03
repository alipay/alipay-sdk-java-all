package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * AI面试-生成面试链接
 *
 * @author auto create
 * @since 1.0, 2026-11-23 15:28:01
 */
public class AlipayCommerceCareerJobinterviewInitializeModel extends AlipayObject {

	private static final long serialVersionUID = 2224311392881693882L;

	/**
	 * 用于报告上岗位展示。不传则默认展示用户面试过程中授权的身份证ID。枚举：MALE（男）、FEMALE（女）
	 */
	@ApiField("candidate_gender")
	private String candidateGender;

	/**
	 * 用于报告上岗位展示。不传则默认展示用户面试过程中授权的身份证ID。传入后可用于配置与用户面试过程中授权的身份证ID一致性校验
	 */
	@ApiField("candidate_id_card")
	private String candidateIdCard;

	/**
	 * 用于报告上岗位展示。不传则默认展示用户面试过程中授权的姓名。
	 */
	@ApiField("candidate_name")
	private String candidateName;

	/**
	 * 用于报告上岗位展示。不传则默认展示用户面试过程中授权的手机号。
	 */
	@ApiField("candidate_phone")
	private String candidatePhone;

	/**
	 * 区分候选人来源，用于按渠道统计分析
	 */
	@ApiField("channel")
	private String channel;

	/**
	 * 岗位所在城市的行政区划编码，传入后可用于面试题目配置，不同的城市配置不同的面试题。
	 */
	@ApiField("job_city_code")
	private String jobCityCode;

	/**
	 * 商户侧岗位标识。
	 */
	@ApiField("job_id")
	private String jobId;

	/**
	 * 用于报告上岗位展示，应与候选人实际面试岗位保持一致。
	 */
	@ApiField("job_name")
	private String jobName;

	/**
	 * 由商户系统提供，一场面试固定使用一个值。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/**
	 * 面试流程、面试题和评估策略的配置集合ID，建议与岗位一对一关联。
	 */
	@ApiField("room_id")
	private String roomId;

	public String getCandidateGender() {
		return this.candidateGender;
	}
	public void setCandidateGender(String candidateGender) {
		this.candidateGender = candidateGender;
	}

	public String getCandidateIdCard() {
		return this.candidateIdCard;
	}
	public void setCandidateIdCard(String candidateIdCard) {
		this.candidateIdCard = candidateIdCard;
	}

	public String getCandidateName() {
		return this.candidateName;
	}
	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public String getCandidatePhone() {
		return this.candidatePhone;
	}
	public void setCandidatePhone(String candidatePhone) {
		this.candidatePhone = candidatePhone;
	}

	public String getChannel() {
		return this.channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getJobCityCode() {
		return this.jobCityCode;
	}
	public void setJobCityCode(String jobCityCode) {
		this.jobCityCode = jobCityCode;
	}

	public String getJobId() {
		return this.jobId;
	}
	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getJobName() {
		return this.jobName;
	}
	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public String getOutBizNo() {
		return this.outBizNo;
	}
	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}

	public String getRoomId() {
		return this.roomId;
	}
	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

}
