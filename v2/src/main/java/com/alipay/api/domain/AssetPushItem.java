package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-26 16:13:01
 */
public class AssetPushItem extends AlipayObject {

	private static final long serialVersionUID = 6887255298323986912L;

	/**
	 * null
	 */
	@ApiListField("attachment_list")
	@ApiField("asset_file_v_o")
	private List<AssetFileVO> attachmentList;

	/**
	 * 资产落库身份（资产级，可覆盖通用身份；为空以通用为准，不为空以此处为准）
	 */
	@ApiField("identity")
	private IngestIdentity identity;

	/**
	 * 源系统推送资产信息的原始字段字符串
	 */
	@ApiField("source_data")
	private String sourceData;

	public List<AssetFileVO> getAttachmentList() {
		return this.attachmentList;
	}
	public void setAttachmentList(List<AssetFileVO> attachmentList) {
		this.attachmentList = attachmentList;
	}

	public IngestIdentity getIdentity() {
		return this.identity;
	}
	public void setIdentity(IngestIdentity identity) {
		this.identity = identity;
	}

	public String getSourceData() {
		return this.sourceData;
	}
	public void setSourceData(String sourceData) {
		this.sourceData = sourceData;
	}

}
