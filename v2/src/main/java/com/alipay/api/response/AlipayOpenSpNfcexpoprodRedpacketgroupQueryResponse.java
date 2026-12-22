package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.RedpacketGroupItem;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nfcexpoprod.redpacketgroup.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-21 09:52:53
 */
public class AlipayOpenSpNfcexpoprodRedpacketgroupQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 4179578427447666357L;

	/** 
	 * null
	 */
	@ApiListField("specs")
	@ApiField("redpacket_group_item")
	private List<RedpacketGroupItem> specs;

	/** 
	 * 红包码组的生产资料准备状态
	 */
	@ApiField("status")
	private String status;

	public void setSpecs(List<RedpacketGroupItem> specs) {
		this.specs = specs;
	}
	public List<RedpacketGroupItem> getSpecs( ) {
		return this.specs;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatus( ) {
		return this.status;
	}

}
