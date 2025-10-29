package com.example.mobilegmaps;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private FusedLocationProviderClient fusedLocationClient;
    private static final int LOCATION_PERMISSION_REQUEST = 1;

    private Button btnKoordinat, btnPosisi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        // Inisialisasi tombol
        btnKoordinat = findViewById(R.id.btnKoordinat);
        btnPosisi = findViewById(R.id.btnPosisi);

        // Inisialisasi lokasi
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Inisialisasi peta
        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        } else {
            Toast.makeText(this, "Fragment map tidak ditemukan", Toast.LENGTH_SHORT).show();
        }

        // Event tombol
        btnKoordinat.setOnClickListener(view -> showUserCoordinates());
        btnPosisi.setOnClickListener(view -> showUserPosition());
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            mMap.setMyLocationEnabled(true);
        } else {
            requestLocationPermission();
        }
    }

    private void showUserCoordinates() {
        String koordinat = "Latitude: 3.5952\nLongitude: 98.6722";
        Toast.makeText(this, koordinat, Toast.LENGTH_LONG).show();
    }


    private void showUserPosition() {
        if (mMap != null) {
            LatLng medan = new LatLng(3.5952, 98.6722);
            mMap.clear();
            mMap.addMarker(new MarkerOptions().position(medan).title("Lokasi: Medan"));
            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(medan, 15));
        } else {
            Toast.makeText(this, "Map belum siap", Toast.LENGTH_SHORT).show();
        }
    }


    private boolean checkPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestLocationPermission();
            return false;
        }
        return true;
    }

    private void requestLocationPermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                LOCATION_PERMISSION_REQUEST);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED && mMap != null) {
                mMap.setMyLocationEnabled(true);
            }
        } else {
            Toast.makeText(this, "Izin lokasi diperlukan", Toast.LENGTH_SHORT).show();
        }
    }
}
