package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 短剧联运上下架
 *
 * @author auto create
 * @since 1.0, 2026-10-29 11:18:24
 */
public class AlipaySocialBaseLifecreationShortplayshelfSetModel extends AlipayObject {

	private static final long serialVersionUID = 8478665811845743892L;

	/**
	 * 操作类型，ON 上架 / OFF 下架
	 */
	@ApiField("action")
	private String action;

	/**
	 * 短剧唯一标识（剧库 ID，即 LCC ID）
	 */
	@ApiField("album_id")
	private String albumId;

	/**
	 * 三方小程序短剧的页面路径
	 */
	@ApiField("page")
	private String page;

	/**
	 * 入参 Query，选填
	 */
	@ApiField("query")
	private String query;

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

	public String getPage() {
		return this.page;
	}
	public void setPage(String page) {
		this.page = page;
	}

	public String getQuery() {
		return this.query;
	}
	public void setQuery(String query) {
		this.query = query;
	}

}
