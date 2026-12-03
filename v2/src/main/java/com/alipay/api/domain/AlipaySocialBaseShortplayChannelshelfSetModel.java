package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 短剧渠道上下架
 *
 * @author auto create
 * @since 1.0, 2026-11-27 09:44:01
 */
public class AlipaySocialBaseShortplayChannelshelfSetModel extends AlipayObject {

	private static final long serialVersionUID = 1647984743889811375L;

	/**
	 * 上下架操作，ON 上架 / OFF 下架
	 */
	@ApiField("action")
	private String action;

	/**
	 * 短剧唯一标识（剧库 ID，即 LCC ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/**
	 * 渠道列表，取值 0 小程序渠道 / 1 原生渠道，与短剧发布接口 channels 口径一致；可传 1 个或 2 个，同一请求的 action 对全部渠道生效
	 */
	@ApiListField("channels")
	@ApiField("string")
	private List<String> channels;

	public String getAction() {
		return this.action;
	}
	public void setAction(String action) {
		this.action = action;
	}

	public String getAlbumId() {
		return this.albumId;
	}
	public void setAlbumId(String albumId) {
		this.albumId = albumId;
	}

	public List<String> getChannels() {
		return this.channels;
	}
	public void setChannels(List<String> channels) {
		this.channels = channels;
	}

}
