package com.example.qrproductscanner.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f0\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ<\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/example/qrproductscanner/data/repository/ScanRepository;", "", "apiService", "Lcom/example/qrproductscanner/data/remote/ApiService;", "scanHistoryDao", "Lcom/example/qrproductscanner/data/local/ScanHistoryDao;", "(Lcom/example/qrproductscanner/data/remote/ApiService;Lcom/example/qrproductscanner/data/local/ScanHistoryDao;)V", "deleteAllScans", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteScan", "scanHistoryItem", "Lcom/example/qrproductscanner/data/model/ScanHistoryItem;", "(Lcom/example/qrproductscanner/data/model/ScanHistoryItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllScans", "", "getAllScansLiveData", "Landroidx/lifecycle/LiveData;", "getScanByQrCode", "qrCode", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertScan", "", "verifyQRCode", "Lretrofit2/Response;", "Lcom/example/qrproductscanner/data/model/ProductResponse;", "phoneNumber", "latitude", "", "longitude", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class ScanRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.qrproductscanner.data.remote.ApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.qrproductscanner.data.local.ScanHistoryDao scanHistoryDao = null;
    
    public ScanRepository(@org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.remote.ApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.local.ScanHistoryDao scanHistoryDao) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object verifyQRCode(@org.jetbrains.annotations.NotNull()
    java.lang.String phoneNumber, @org.jetbrains.annotations.NotNull()
    java.lang.String qrCode, @org.jetbrains.annotations.Nullable()
    java.lang.Double latitude, @org.jetbrains.annotations.Nullable()
    java.lang.Double longitude, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.qrproductscanner.data.model.ProductResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.example.qrproductscanner.data.model.ScanHistoryItem>> getAllScansLiveData() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAllScans(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.qrproductscanner.data.model.ScanHistoryItem>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertScan(@org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.model.ScanHistoryItem scanHistoryItem, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteScan(@org.jetbrains.annotations.NotNull()
    com.example.qrproductscanner.data.model.ScanHistoryItem scanHistoryItem, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteAllScans(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getScanByQrCode(@org.jetbrains.annotations.NotNull()
    java.lang.String qrCode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.qrproductscanner.data.model.ScanHistoryItem> $completion) {
        return null;
    }
}