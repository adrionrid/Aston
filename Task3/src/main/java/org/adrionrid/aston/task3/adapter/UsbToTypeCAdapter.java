package org.adrionrid.aston.task3.adapter;

import java.util.Objects;

public final class UsbToTypeCAdapter implements TypeC {
    private final USB usbDevice;

    public UsbToTypeCAdapter(final USB usbDevice) { 
        this.usbDevice = usbDevice; 
    }
    
    @Override
    public void connectTypeC() { 
        usbDevice.connectUSB(); 
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final UsbToTypeCAdapter adapter = (UsbToTypeCAdapter) o;
        return Objects.equals(usbDevice, adapter.usbDevice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usbDevice);
    }
}
