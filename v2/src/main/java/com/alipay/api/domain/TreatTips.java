package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号就医提示信息
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class TreatTips extends AlipayObject {

	private static final long serialVersionUID = 3755474834324222385L;

	/**
	 * 副标题
	 */
	@ApiField("second_title")
	private String secondTitle;

	/**
	 * 主标题
	 */
	@ApiField("title")
	private String title;

	/**
	 * 就医攻略query词
	 */
	@ApiField("treat_action_query")
	private String treatActionQuery;

	/**
	 * 文案
	 */
	@ApiField("treat_action_txt")
	private String treatActionTxt;

	/**
	 * 提示logo
	 */
	@ApiField("treat_logo")
	private String treatLogo;

	/**
	 * 提示样式，对应 Java int 类型 treatStyle。
	 */
	@ApiField("treat_style")
	private Long treatStyle;

	/**
	 * 就医补贴，对应 TreatTipsRedEnvelope。
	 */
	@ApiField("treat_tips_red_envelope")
	private TreatTipsRedEnvelope treatTipsRedEnvelope;

	public String getSecondTitle() {
		return this.secondTitle;
	}
	public void setSecondTitle(String secondTitle) {
		this.secondTitle = secondTitle;
	}

	public String getTitle() {
		return this.title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getTreatActionQuery() {
		return this.treatActionQuery;
	}
	public void setTreatActionQuery(String treatActionQuery) {
		this.treatActionQuery = treatActionQuery;
	}

	public String getTreatActionTxt() {
		return this.treatActionTxt;
	}
	public void setTreatActionTxt(String treatActionTxt) {
		this.treatActionTxt = treatActionTxt;
	}

	public String getTreatLogo() {
		return this.treatLogo;
	}
	public void setTreatLogo(String treatLogo) {
		this.treatLogo = treatLogo;
	}

	public Long getTreatStyle() {
		return this.treatStyle;
	}
	public void setTreatStyle(Long treatStyle) {
		this.treatStyle = treatStyle;
	}

	public TreatTipsRedEnvelope getTreatTipsRedEnvelope() {
		return this.treatTipsRedEnvelope;
	}
	public void setTreatTipsRedEnvelope(TreatTipsRedEnvelope treatTipsRedEnvelope) {
		this.treatTipsRedEnvelope = treatTipsRedEnvelope;
	}

}
