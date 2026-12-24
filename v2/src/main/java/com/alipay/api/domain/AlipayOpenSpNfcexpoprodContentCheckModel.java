package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 内容审核
 *
 * @author auto create
 * @since 1.0, 2026-12-21 09:58:01
 */
public class AlipayOpenSpNfcexpoprodContentCheckModel extends AlipayObject {

	private static final long serialVersionUID = 7156521123373357345L;

	/**
	 * 平台生成的审核批次号。首次送审时只传 items，查询审核结果时只传首次送审返回的 request_id
	 */
	@ApiField("audit_batch_id")
	private String auditBatchId;

	/**
	 * null
	 */
	@ApiListField("items")
	@ApiField("content_check_item")
	private List<ContentCheckItem> items;

	public String getAuditBatchId() {
		return this.auditBatchId;
	}
	public void setAuditBatchId(String auditBatchId) {
		this.auditBatchId = auditBatchId;
	}

	public List<ContentCheckItem> getItems() {
		return this.items;
	}
	public void setItems(List<ContentCheckItem> items) {
		this.items = items;
	}

}
