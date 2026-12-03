package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 质检内容提交
 *
 * @author auto create
 * @since 1.0, 2026-11-20 10:48:58
 */
public class DatadigitalAicsDtcontroldcDetectSubmitModel extends AlipayObject {

	private static final long serialVersionUID = 2216568134193697126L;

	/**
	 * 应用名称
	 */
	@ApiField("app_name")
	private String appName;

	/**
	 * 业务id
	 */
	@ApiField("biz_id")
	private String bizId;

	/**
	 * 实例
	 */
	@ApiField("instance")
	private String instance;

	/**
	 * 请求参数
	 */
	@ApiField("param")
	private String param;

	/**
	 * 质检内容
	 */
	@ApiField("qc_content")
	private QcContent qcContent;

	/**
	 * 质检id
	 */
	@ApiField("qc_id")
	private String qcId;

	/**
	 * 租户id
	 */
	@ApiField("tnt_inst_id")
	private String tntInstId;

	/**
	 * 三方租户id
	 */
	@ApiField("trilateral_tnt_inst_id")
	private String trilateralTntInstId;

	public String getAppName() {
		return this.appName;
	}
	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getBizId() {
		return this.bizId;
	}
	public void setBizId(String bizId) {
		this.bizId = bizId;
	}

	public String getInstance() {
		return this.instance;
	}
	public void setInstance(String instance) {
		this.instance = instance;
	}

	public String getParam() {
		return this.param;
	}
	public void setParam(String param) {
		this.param = param;
	}

	public QcContent getQcContent() {
		return this.qcContent;
	}
	public void setQcContent(QcContent qcContent) {
		this.qcContent = qcContent;
	}

	public String getQcId() {
		return this.qcId;
	}
	public void setQcId(String qcId) {
		this.qcId = qcId;
	}

	public String getTntInstId() {
		return this.tntInstId;
	}
	public void setTntInstId(String tntInstId) {
		this.tntInstId = tntInstId;
	}

	public String getTrilateralTntInstId() {
		return this.trilateralTntInstId;
	}
	public void setTrilateralTntInstId(String trilateralTntInstId) {
		this.trilateralTntInstId = trilateralTntInstId;
	}

}
