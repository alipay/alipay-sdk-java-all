package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.EnterpriseCorrectionEntityDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.enterprise.correction.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-11 14:22:59
 */
public class AnttechOceanbaseEnterpriseCorrectionBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 3168218111867682852L;

	/** 
	 * 业务成功时返回当前页企业列表，未匹配时为空列表或省略。
	 */
	@ApiListField("records")
	@ApiField("enterprise_correction_entity_d_t_o")
	private List<EnterpriseCorrectionEntityDTO> records;

	/** 
	 * 业务成功时返回符合条件的企业记录总数，未匹配时为 0。
	 */
	@ApiField("total")
	private Long total;

	public void setRecords(List<EnterpriseCorrectionEntityDTO> records) {
		this.records = records;
	}
	public List<EnterpriseCorrectionEntityDTO> getRecords( ) {
		return this.records;
	}

	public void setTotal(Long total) {
		this.total = total;
	}
	public Long getTotal( ) {
		return this.total;
	}

}
