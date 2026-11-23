package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 面试状态为FINISHED 时返回，面试详情信息
 *
 * @author auto create
 * @since 1.0, 2026-11-16 13:58:01
 */
public class InterviewDetail extends AlipayObject {

	private static final long serialVersionUID = 3474219519798722273L;

	/**
	 * null
	 */
	@ApiListField("competency_details")
	@ApiField("competency_details")
	private List<CompetencyDetails> competencyDetails;

	/**
	 * 综合评估
	 */
	@ApiField("comprehensive_evaluation")
	private ComprehensiveEvaluation comprehensiveEvaluation;

	/**
	 * null
	 */
	@ApiListField("detection_detail")
	@ApiField("detection_detail")
	private List<DetectionDetail> detectionDetail;

	/**
	 * null
	 */
	@ApiListField("question_details")
	@ApiField("question_details")
	private List<QuestionDetails> questionDetails;

	public List<CompetencyDetails> getCompetencyDetails() {
		return this.competencyDetails;
	}
	public void setCompetencyDetails(List<CompetencyDetails> competencyDetails) {
		this.competencyDetails = competencyDetails;
	}

	public ComprehensiveEvaluation getComprehensiveEvaluation() {
		return this.comprehensiveEvaluation;
	}
	public void setComprehensiveEvaluation(ComprehensiveEvaluation comprehensiveEvaluation) {
		this.comprehensiveEvaluation = comprehensiveEvaluation;
	}

	public List<DetectionDetail> getDetectionDetail() {
		return this.detectionDetail;
	}
	public void setDetectionDetail(List<DetectionDetail> detectionDetail) {
		this.detectionDetail = detectionDetail;
	}

	public List<QuestionDetails> getQuestionDetails() {
		return this.questionDetails;
	}
	public void setQuestionDetails(List<QuestionDetails> questionDetails) {
		this.questionDetails = questionDetails;
	}

}
