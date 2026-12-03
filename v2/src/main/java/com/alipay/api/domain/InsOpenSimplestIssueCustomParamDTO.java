package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 保险极简投保定制参数
 *
 * @author auto create
 * @since 1.0, 2026-11-06 19:15:10
 */
public class InsOpenSimplestIssueCustomParamDTO extends AlipayObject {

	private static final long serialVersionUID = 6414581679261366144L;

	/**
	 * 市
	 */
	@ApiField("city")
	private String city;

	/**
	 * 职业名称
	 */
	@ApiField("job")
	private String job;

	/**
	 * 职业类别
	 */
	@ApiField("job_category")
	private String jobCategory;

	/**
	 * 省份
	 */
	@ApiField("province")
	private String province;

	/**
	 * 是否跳过风控核保
	 */
	@ApiField("skip_risk_underwrite")
	private Boolean skipRiskUnderwrite;

	public String getCity() {
		return this.city;
	}
	public void setCity(String city) {
		this.city = city;
	}

	public String getJob() {
		return this.job;
	}
	public void setJob(String job) {
		this.job = job;
	}

	public String getJobCategory() {
		return this.jobCategory;
	}
	public void setJobCategory(String jobCategory) {
		this.jobCategory = jobCategory;
	}

	public String getProvince() {
		return this.province;
	}
	public void setProvince(String province) {
		this.province = province;
	}

	public Boolean getSkipRiskUnderwrite() {
		return this.skipRiskUnderwrite;
	}
	public void setSkipRiskUnderwrite(Boolean skipRiskUnderwrite) {
		this.skipRiskUnderwrite = skipRiskUnderwrite;
	}

}
