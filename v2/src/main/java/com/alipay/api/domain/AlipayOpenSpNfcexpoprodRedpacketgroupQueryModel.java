package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 红包码组详情查询
 *
 * @author auto create
 * @since 1.0, 2026-12-21 09:52:53
 */
public class AlipayOpenSpNfcexpoprodRedpacketgroupQueryModel extends AlipayObject {

	private static final long serialVersionUID = 2548421676224151391L;

	/**
	 * 需要查询的红包码组编号
	 */
	@ApiField("red_packet_group_id")
	private String redPacketGroupId;

	public String getRedPacketGroupId() {
		return this.redPacketGroupId;
	}
	public void setRedPacketGroupId(String redPacketGroupId) {
		this.redPacketGroupId = redPacketGroupId;
	}

}
