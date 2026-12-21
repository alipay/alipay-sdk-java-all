package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 查询企业业务订正信息
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:16:39
 */
public class AnttechOceanbaseEnterpriseCorrectionBatchqueryModel extends AlipayObject {

	private static final long serialVersionUID = 6768127559563966166L;

	/**
	 * 查询操作固定为 query。
	 */
	@ApiField("action")
	private String action;

	/**
	 * 企业名称模糊匹配，企业、组织或认证记录 ID 精确匹配。
	 */
	@ApiField("keyword")
	private String keyword;

	/**
	 * 订正模块，支持 PRIMARY_ACCOUNT 和 ENTERPRISE_PROFILE。
	 */
	@ApiField("module")
	private String module;

	/**
	 * 由 IAM 从员工登录态获取的操作人标识。
	 */
	@ApiField("operator")
	private String operator;

	/**
	 * 页码，从 1 开始，省略时为 1。
	 */
	@ApiField("page_no")
	private Long pageNo;

	/**
	 * 每页返回记录数，范围 1 到 100，省略时为 20。
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * IAM生成的Unix毫秒时间戳，用于服务间签名校验。core接受过去60秒至未来10秒内的请求。此字段位于biz_content内，与网关公共timestamp分开。
	 */
	@ApiField("request_time")
	private Long requestTime;

	/**
	 * 旧版本兼容字段，当前调用无需传入，服务端忽略此值。接口调用身份由OpenAPI公共参数sign及RSA2验签和平台授权校验，本字段不参与鉴权。
	 */
	@ApiField("signature")
	private String signature;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getKeyword() {
		return this.keyword;
	}
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public String getModule() {
		return this.module;
	}
	public void setModule(String module) {
		this.module = module;
	}

	public String getOperator() {
		return this.operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}

	public Long getPageNo() {
		return this.pageNo;
	}
	public void setPageNo(Long pageNo) {
		this.pageNo = pageNo;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public Long getRequestTime() {
		return this.requestTime;
	}
	public void setRequestTime(Long requestTime) {
		this.requestTime = requestTime;
	}

	public String getSignature() {
		return this.signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}

}
