package com.example.qrproductscanner.ui.history;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000f"}, d2 = {"Lcom/example/qrproductscanner/ui/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/qrproductscanner/data/repository/ScanRepository;", "(Lcom/example/qrproductscanner/data/repository/ScanRepository;)V", "scanHistory", "Landroidx/lifecycle/LiveData;", "", "Lcom/example/qrproductscanner/data/model/ScanHistoryItem;", "getScanHistory", "()Landroidx/lifecycle/LiveData;", "deleteAllHistory", "", "deleteScan", "scanHistoryItem", "app_release"})
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.qrproductscanner.data.repository.ScanRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.example.qrproductscanner.data.model.ScanHistoryItem>> scanHistory = null;
    
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.repository.ScanRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.qrproductscanner.data.model.ScanHistoryItem>> getScanHistory() {
        return null;
    }
    
    public final void deleteAllHistory() {
    }
    
    public final void deleteScan(@org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.model.ScanHistoryItem scanHistoryItem) {
    }
}