package com.example.qrproductscanner.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tH\u00a7@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/example/qrproductscanner/data/remote/ApiService;", "", "verifyQRCode", "Lretrofit2/Response;", "Lcom/example/qrproductscanner/data/model/ProductResponse;", "phoneNumber", "", "qrCode", "latitude", "", "longitude", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/v1/consumers/verify_qr_code")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object verifyQRCode(@retrofit2.http.Query(value = "phone_number")
    @org.jetbrains.annotations.NotNull()
    java.lang.String phoneNumber, @retrofit2.http.Query(value = "qr_code")
    @org.jetbrains.annotations.NotNull()
    java.lang.String qrCode, @retrofit2.http.Query(value = "latitude")
    @org.jetbrains.annotations.Nullable()
    java.lang.Double latitude, @retrofit2.http.Query(value = "longitude")
    @org.jetbrains.annotations.Nullable()
    java.lang.Double longitude, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.qrproductscanner.data.model.ProductResponse>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}