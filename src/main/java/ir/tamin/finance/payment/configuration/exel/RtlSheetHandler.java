package ir.tamin.finance.payment.configuration.exel;

import com.alibaba.excel.write.handler.SheetWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteWorkbookHolder;
import org.apache.poi.ss.usermodel.Sheet;

public class RtlSheetHandler implements SheetWriteHandler {

    @Override
    public void afterSheetCreate(WriteWorkbookHolder workbookHolder,
                                 WriteSheetHolder sheetHolder) {
        Sheet sheet = sheetHolder.getSheet();
        sheet.setRightToLeft(true);
    }
}
