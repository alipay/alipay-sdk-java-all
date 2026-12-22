package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-12-04 18:23:00
 */
public class AcademicTeachingClassNodeInfo extends AlipayObject {

	private static final long serialVersionUID = 3459175787114993885L;

	/**
	 * 与创建教学班node_ids对应的组织节点ID
	 */
	@ApiField("node_id")
	private String nodeId;

	/**
	 * 关联组织节点展示名称
	 */
	@ApiField("node_name")
	private String nodeName;

	public String getNodeId() {
		return this.nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getNodeName() {
		return this.nodeName;
	}
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

}
