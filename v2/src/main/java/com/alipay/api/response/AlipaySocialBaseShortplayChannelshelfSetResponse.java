package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.ChannelShelfStatusInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.social.base.shortplay.channelshelf.set response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-27 09:48:01
 */
public class AlipaySocialBaseShortplayChannelshelfSetResponse extends AlipayResponse {

	private static final long serialVersionUID = 1669134374346575576L;

	/** 
	 * 短剧唯一标识（剧库ID，即 LCC ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/** 
	 * 渠道分发状态列表
	 */
	@ApiListField("channel_status")
	@ApiField("channel_shelf_status_info")
	private List<ChannelShelfStatusInfo> channelStatus;

	public void setAlbumId(String albumId) {
		this.albumId = albumId;
	}
	public String getAlbumId( ) {
		return this.albumId;
	}

	public void setChannelStatus(List<ChannelShelfStatusInfo> channelStatus) {
		this.channelStatus = channelStatus;
	}
	public List<ChannelShelfStatusInfo> getChannelStatus( ) {
		return this.channelStatus;
	}

}
