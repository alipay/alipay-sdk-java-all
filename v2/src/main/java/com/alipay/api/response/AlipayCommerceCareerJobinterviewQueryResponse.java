package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.BasicInfo;
import com.alipay.api.domain.EliminationRuleDetailItem;
import com.alipay.api.domain.InterviewDetail;
import com.alipay.api.domain.ReportUrlItem;
import com.alipay.api.domain.SocialRiskInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.career.jobinterview.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-16 13:58:01
 */
public class AlipayCommerceCareerJobinterviewQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2147459976682439287L;

	/** 
	 * 候选人基本信息
	 */
	@ApiField("basic_info")
	private BasicInfo basicInfo;

	/** 
	 * null
	 */
	@ApiListField("elimination_rule_detail")
	@ApiField("elimination_rule_detail_item")
	private List<EliminationRuleDetailItem> eliminationRuleDetail;

	/** 
	 * 发起本次候选人邀约的时间
	 */
	@ApiField("initiate_start_time")
	private String initiateStartTime;

	/** 
	 * 面试状态为FINISHED 时返回，面试详情信息
	 */
	@ApiField("interview_detail")
	private InterviewDetail interviewDetail;

	/** 
	 * 候选人完成作答的时间，不等同于报告生成时间。
	 */
	@ApiField("interview_end_time")
	private String interviewEndTime;

	/** 
	 * 面试状态为FINISHED 时返回，PASS 通过，NOT_PASS 不通过，PENDINGAI 待定。
	 */
	@ApiField("interview_qualified")
	private String interviewQualified;

	/** 
	 * 候选人开始面试的时间。
	 */
	@ApiField("interview_start_time")
	private String interviewStartTime;

	/** 
	 * 面试状态为FINISHED 时返回，面试表现的总体评价。
	 */
	@ApiField("interview_summary")
	private String interviewSummary;

	/** 
	 * 查询到订单时返回；status=NOT_CREATED 时不返回。
	 */
	@ApiField("order_no")
	private String orderNo;

	/** 
	 * 原样返回查询请求中的商户业务流水号。
	 */
	@ApiField("out_biz_no")
	private String outBizNo;

	/** 
	 * 面试状态为FINISHED 时返回，报告有效截止时间。
	 */
	@ApiField("report_expire_time")
	private String reportExpireTime;

	/** 
	 * 面试状态为FINISHED 时返回，报告生成时间。
	 */
	@ApiField("report_generation_time")
	private String reportGenerationTime;

	/** 
	 * null
	 */
	@ApiListField("report_url_list")
	@ApiField("report_url_item")
	private List<ReportUrlItem> reportUrlList;

	/** 
	 * 面试状态为FINISHED 时返回，面试得分。
	 */
	@ApiField("score")
	private Long score;

	/** 
	 * 面试状态为FINISHED 时返回，社会风险信息
	 */
	@ApiField("social_risk_info")
	private SocialRiskInfo socialRiskInfo;

	/** 
	 * AI面试状态。
	 */
	@ApiField("status")
	private String status;

	public void setBasicInfo(BasicInfo basicInfo) {
		this.basicInfo = basicInfo;
	}
	public BasicInfo getBasicInfo( ) {
		return this.basicInfo;
	}

	public void setEliminationRuleDetail(List<EliminationRuleDetailItem> eliminationRuleDetail) {
		this.eliminationRuleDetail = eliminationRuleDetail;
	}
	public List<EliminationRuleDetailItem> getEliminationRuleDetail( ) {
		return this.eliminationRuleDetail;
	}

	public void setInitiateStartTime(String initiateStartTime) {
		this.initiateStartTime = initiateStartTime;
	}
	public String getInitiateStartTime( ) {
		return this.initiateStartTime;
	}

	public void setInterviewDetail(InterviewDetail interviewDetail) {
		this.interviewDetail = interviewDetail;
	}
	public InterviewDetail getInterviewDetail( ) {
		return this.interviewDetail;
	}

	public void setInterviewEndTime(String interviewEndTime) {
		this.interviewEndTime = interviewEndTime;
	}
	public String getInterviewEndTime( ) {
		return this.interviewEndTime;
	}

	public void setInterviewQualified(String interviewQualified) {
		this.interviewQualified = interviewQualified;
	}
	public String getInterviewQualified( ) {
		return this.interviewQualified;
	}

	public void setInterviewStartTime(String interviewStartTime) {
		this.interviewStartTime = interviewStartTime;
	}
	public String getInterviewStartTime( ) {
		return this.interviewStartTime;
	}

	public void setInterviewSummary(String interviewSummary) {
		this.interviewSummary = interviewSummary;
	}
	public String getInterviewSummary( ) {
		return this.interviewSummary;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	public String getOrderNo( ) {
		return this.orderNo;
	}

	public void setOutBizNo(String outBizNo) {
		this.outBizNo = outBizNo;
	}
	public String getOutBizNo( ) {
		return this.outBizNo;
	}

	public void setReportExpireTime(String reportExpireTime) {
		this.reportExpireTime = reportExpireTime;
	}
	public String getReportExpireTime( ) {
		return this.reportExpireTime;
	}

	public void setReportGenerationTime(String reportGenerationTime) {
		this.reportGenerationTime = reportGenerationTime;
	}
	public String getReportGenerationTime( ) {
		return this.reportGenerationTime;
	}

	public void setReportUrlList(List<ReportUrlItem> reportUrlList) {
		this.reportUrlList = reportUrlList;
	}
	public List<ReportUrlItem> getReportUrlList( ) {
		return this.reportUrlList;
	}

	public void setScore(Long score) {
		this.score = score;
	}
	public Long getScore( ) {
		return this.score;
	}

	public void setSocialRiskInfo(SocialRiskInfo socialRiskInfo) {
		this.socialRiskInfo = socialRiskInfo;
	}
	public SocialRiskInfo getSocialRiskInfo( ) {
		return this.socialRiskInfo;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
