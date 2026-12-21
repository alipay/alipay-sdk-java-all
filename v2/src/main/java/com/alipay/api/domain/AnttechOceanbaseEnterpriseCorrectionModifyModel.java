package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 预检并执行企业业务订正
 *
 * @author auto create
 * @since 1.0, 2026-12-11 14:16:40
 */
public class AnttechOceanbaseEnterpriseCorrectionModifyModel extends AlipayObject {

	private static final long serialVersionUID = 1131559423256561761L;

	/**
	 * 操作类型，预检为 precheck，执行为 execute。
	 */
	@ApiField("action")
	private String action;

	/**
	 * 企业实体标识，预检时必填。先调用 anttech.oceanbase.enterprise.correction.batchquery 查询企业，再取所选记录的 records[].entity_id。
	 */
	@ApiField("entity_id")
	private String entityId;

	/**
	 * 订正模块，主账号为 PRIMARY_ACCOUNT，企业资料为 ENTERPRISE_PROFILE。
	 */
	@ApiField("module")
	private String module;

	/**
	 * 由 IAM 从员工登录态获取的操作人标识。
	 */
	@ApiField("operator")
	private String operator;

	/**
	 * 执行时可填写的操作原因，最多 500 字符。
	 */
	@ApiField("reason")
	private String reason;

	/**
	 * IAM生成的Unix毫秒时间戳，用于服务间签名校验。core仅接受过去60秒至未来10秒内的请求。此字段位于biz_content内，不是网关公共请求时间。
	 */
	@ApiField("request_time")
	private Long requestTime;

	/**
	 * 企业资料预检时必填。NAMES 表示名称，IDENTIFIERS 表示证件号码和 BID，可同时选择。
	 */
	@ApiListField("selected_groups")
	@ApiField("string")
	private List<String> selectedGroups;

	/**
	 * 旧版本兼容字段，当前调用无需传入，服务端忽略此值。接口调用身份由OpenAPI公共参数sign及RSA2验签和平台授权校验，本字段不参与鉴权。
	 */
	@ApiField("signature")
	private String signature;

	/**
	 * 执行时必填，原样传入本次预检返回的凭据，凭据有效期为 10 分钟。
	 */
	@ApiField("snapshot_token")
	private String snapshotToken;

	/**
	 * 预检时必填。主账号订正传 UID、手机号或邮箱，企业资料订正传目标企业完整名称。
	 */
	@ApiField("target")
	private String target;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getEntityId() {
		return this.entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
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

	public String getReason() {
		return this.reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}

	public Long getRequestTime() {
		return this.requestTime;
	}
	public void setRequestTime(Long requestTime) {
		this.requestTime = requestTime;
	}

	public List<String> getSelectedGroups() {
		return this.selectedGroups;
	}
	public void setSelectedGroups(List<String> selectedGroups) {
		this.selectedGroups = selectedGroups;
	}

	public String getSignature() {
		return this.signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}

	public String getSnapshotToken() {
		return this.snapshotToken;
	}
	public void setSnapshotToken(String snapshotToken) {
		this.snapshotToken = snapshotToken;
	}

	public String getTarget() {
		return this.target;
	}
	public void setTarget(String target) {
		this.target = target;
	}

}
