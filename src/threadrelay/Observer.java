/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package threadrelay;

/**
 *
 * @author io
 */
public interface Observer {

    /**
     *
     * @param numeroCorsore numero del corridore
     * @param valore percentuale del corridore
     */
    public void update(int numeroCorsore, int valore);
}
