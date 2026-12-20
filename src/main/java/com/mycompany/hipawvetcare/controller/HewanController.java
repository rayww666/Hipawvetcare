    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */
    package com.mycompany.hipawvetcare.controller;

    import com.mycompany.hipawvetcare.model.Hewan;
    import com.mycompany.hipawvetcare.service.IHewanService;

    import java.util.List;
    import java.sql.SQLException;

    /**
     *
     * @author Ray Wishnu
     */
    public class HewanController {

        private final IHewanService hewanService;

        public HewanController(IHewanService hewanService) {
            this.hewanService = hewanService;
        }

        public boolean addHewan(String nama, String jenis, String ras, int umur, int idUser) throws SQLException {
            return hewanService.addHewan(
                    nama,
                    jenis,
                    ras,
                    umur,
                    idUser
            );
        }

        public List<Hewan> getHewanByUserId(int idUser) throws SQLException {
            return hewanService.getHewanByUserId(idUser);
        }

        public boolean deleteHewan(int idHewan, int idUser) throws SQLException{
            return hewanService.deleteHewan(idHewan, idUser);
        }
    }
