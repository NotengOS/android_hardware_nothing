package com.nothing.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface INtApplicationThreadCallback extends IInterface {
    public static final String DESCRIPTOR = "com.nothing.internal.INtApplicationThreadCallback";

    void onDumpLooper(String str) throws RemoteException;

    public static class Default implements INtApplicationThreadCallback {
        @Override // com.nothing.internal.INtApplicationThreadCallback
        public void onDumpLooper(String log) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements INtApplicationThreadCallback {
        static final int TRANSACTION_onDumpLooper = 1;

        public Stub() {
            attachInterface(this, INtApplicationThreadCallback.DESCRIPTOR);
        }

        public static INtApplicationThreadCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INtApplicationThreadCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INtApplicationThreadCallback)) {
                return (INtApplicationThreadCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "onDumpLooper";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(INtApplicationThreadCallback.DESCRIPTOR);
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onDumpLooper(_arg0);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static final class Proxy implements INtApplicationThreadCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return INtApplicationThreadCallback.DESCRIPTOR;
            }

            @Override // com.nothing.internal.INtApplicationThreadCallback
            public void onDumpLooper(String log) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INtApplicationThreadCallback.DESCRIPTOR);
                    _data.writeString(log);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
