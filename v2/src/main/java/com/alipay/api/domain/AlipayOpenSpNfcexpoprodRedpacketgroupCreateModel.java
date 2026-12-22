package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 生成红包码组
 *
 * @author auto create
 * @since 1.0, 2026-12-21 12:48:06
 */
public class AlipayOpenSpNfcexpoprodRedpacketgroupCreateModel extends AlipayObject {

	private static final long serialVersionUID = 4637751385973876585L;

	/**
	 * 送审时由平台生成，创建码组时查询审核结果
	 */
	@ApiField("audit_batch_id")
	private String auditBatchId;

	/**
	 * null
	 */
	@ApiListField("specs")
	@ApiField("redpacket_group_item")
	private List<RedpacketGroupItem> specs;

	public String getAuditBatchId() {
		return this.auditBatchId;
	}
	public void setAuditBatchId(String auditBatchId) {
		this.auditBatchId = auditBatchId;
	}

	public List<RedpacketGroupItem> getSpecs() {
		return this.specs;
	}
	public void setSpecs(List<RedpacketGroupItem> specs) {
		this.specs = specs;
	}

}
