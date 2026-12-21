package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 身份核验项目创建
 *
 * @author auto create
 * @since 1.0, 2026-12-12 19:43:01
 */
public class AlipayEbppIndustryOfflinelaborProjectCreateModel extends AlipayObject {

	private static final long serialVersionUID = 1166518857919372796L;

	/**
	 * 教育经验
	 */
	@ApiField("edu_level")
	private String eduLevel;

	/**
	 * 工作经验
	 */
	@ApiField("experience_level")
	private String experienceLevel;

	/**
	 * 服务商内部岗位 id
	 */
	@ApiField("job_id")
	private String jobId;

	/**
	 * 岗位名
	 */
	@ApiField("job_name")
	private String jobName;

	/**
	 * 岗位类型清单
	 */
	@ApiField("job_type")
	private String jobType;

	/**
	 * 显示传入核验场景，不传默认为电子签约验证
	 */
	@ApiField("product_scene")
	private String productScene;

	/**
	 * 服务商内部项目 id
	 */
	@ApiField("project_id")
	private String projectId;

	/**
	 * 项目名
	 */
	@ApiField("project_name")
	private String projectName;

	public String getEduLevel() {
		return this.eduLevel;
	}
	public void setEduLevel(String eduLevel) {
		this.eduLevel = eduLevel;
	}

	public String getExperienceLevel() {
		return this.experienceLevel;
	}
	public void setExperienceLevel(String experienceLevel) {
		this.experienceLevel = experienceLevel;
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

	public String getJobType() {
		return this.jobType;
	}
	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getProductScene() {
		return this.productScene;
	}
	public void setProductScene(String productScene) {
		this.productScene = productScene;
	}

	public String getProjectId() {
		return this.projectId;
	}
	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return this.projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

}
