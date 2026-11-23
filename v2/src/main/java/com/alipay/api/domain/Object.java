package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 具体项目参数
 *
 * @author auto create
 * @since 1.0, 2026-11-12 09:53:01
 */
public class Object extends AlipayObject {

	private static final long serialVersionUID = 8531422847735256278L;

	/**
	 * null
	 */
	@ApiListField("doc_ids")
	@ApiField("string")
	private List<String> docIds;

	/**
	 * null
	 */
	@ApiListField("doc_media_type")
	@ApiField("string")
	private List<String> docMediaType;

	/**
	 * null
	 */
	@ApiListField("ids")
	@ApiField("number")
	private List<Long> ids;

	/**
	 * 是否限制三天查询
	 */
	@ApiField("is_query_update_time")
	private Boolean isQueryUpdateTime;

	/**
	 * null
	 */
	@ApiListField("levels")
	@ApiField("string")
	private List<String> levels;

	/**
	 * 开始页码
	 */
	@ApiField("page_now")
	private Long pageNow;

	/**
	 * 每页行数
	 */
	@ApiField("page_size")
	private Long pageSize;

	/**
	 * null
	 */
	@ApiListField("project_ids")
	@ApiField("number")
	private List<Long> projectIds;

	/**
	 * null
	 */
	@ApiListField("status")
	@ApiField("string")
	private List<String> status;

	/**
	 * null
	 */
	@ApiListField("tag_ids")
	@ApiField("number")
	private List<Long> tagIds;

	/**
	 * 预警消息类型
	 */
	@ApiField("type")
	private String type;

	public List<String> getDocIds() {
		return this.docIds;
	}
	public void setDocIds(List<String> docIds) {
		this.docIds = docIds;
	}

	public List<String> getDocMediaType() {
		return this.docMediaType;
	}
	public void setDocMediaType(List<String> docMediaType) {
		this.docMediaType = docMediaType;
	}

	public List<Long> getIds() {
		return this.ids;
	}
	public void setIds(List<Long> ids) {
		this.ids = ids;
	}

	public Boolean getIsQueryUpdateTime() {
		return this.isQueryUpdateTime;
	}
	public void setIsQueryUpdateTime(Boolean isQueryUpdateTime) {
		this.isQueryUpdateTime = isQueryUpdateTime;
	}

	public List<String> getLevels() {
		return this.levels;
	}
	public void setLevels(List<String> levels) {
		this.levels = levels;
	}

	public Long getPageNow() {
		return this.pageNow;
	}
	public void setPageNow(Long pageNow) {
		this.pageNow = pageNow;
	}

	public Long getPageSize() {
		return this.pageSize;
	}
	public void setPageSize(Long pageSize) {
		this.pageSize = pageSize;
	}

	public List<Long> getProjectIds() {
		return this.projectIds;
	}
	public void setProjectIds(List<Long> projectIds) {
		this.projectIds = projectIds;
	}

	public List<String> getStatus() {
		return this.status;
	}
	public void setStatus(List<String> status) {
		this.status = status;
	}

	public List<Long> getTagIds() {
		return this.tagIds;
	}
	public void setTagIds(List<Long> tagIds) {
		this.tagIds = tagIds;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

}
