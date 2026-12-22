package com.alipay.api.response;

import com.alipay.api.internal.mapping.ApiField;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.open.sp.nfcexpoprod.redpacketgroup.create response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-21 12:48:06
 */
public class AlipayOpenSpNfcexpoprodRedpacketgroupCreateResponse extends AlipayResponse {

	private static final long serialVersionUID = 5739393352946918593L;

	/** 
	 * 红包码组编号，由平台生成。查询码组和创建碰红包订单时原样传入同名字段
	 */
	@ApiField("red_packet_group_id")
	private String redPacketGroupId;

	public void setRedPacketGroupId(String redPacketGroupId) {
		this.redPacketGroupId = redPacketGroupId;
	}
	public String getRedPacketGroupId( ) {
		return this.redPacketGroupId;
	}

}
