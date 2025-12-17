package graphql;

import business.UniteEnseignementBusiness;
import business.ModuleBusiness;

import com.coxautodev.graphql.tools.GraphQLRootResolver;

import entities.UniteEnseignement;
import entities.Module;

public class MutationResolver implements GraphQLRootResolver {


    private UniteEnseignementBusiness ueHelper;
    private ModuleBusiness moduleHelper;


    public MutationResolver() {
        ueHelper = new UniteEnseignementBusiness();
        moduleHelper = new ModuleBusiness();
    }


    public boolean addUniteEnseignement(
            int code,
            String domaine,
            String responsable,
            int credits,
            int semestre
    ) {
        UniteEnseignement ue =
                new UniteEnseignement(code, domaine, responsable, credits, semestre);
        return ueHelper.addUniteEnseignement(ue);
    }

    public boolean updateUniteEnseignement(
            int code,
            String domaine,
            String responsable,
            int credits,
            int semestre
    ) {
        UniteEnseignement updatedUE =
                new UniteEnseignement(code, domaine, responsable, credits, semestre);
        return ueHelper.updateUniteEnseignement(code, updatedUE);
    }

    public boolean deleteUniteEnseignement(int code) {
        return ueHelper.deleteUniteEnseignement(code);
    }


    public boolean addModule(
            String matricule,
            String nom,
            int coefficient,
            int volumeHoraire,
            Module.TypeModule type,
            int ueCode
    ) {
        UniteEnseignement ue = new UniteEnseignement();
        ue.setCode(ueCode);

        Module module = new Module(
                matricule,
                nom,
                coefficient,
                volumeHoraire,
                type,
                ue
        );

        return moduleHelper.addModule(module);
    }

    public boolean updateModule(
            String matricule,
            String nom,
            int coefficient,
            int volumeHoraire,
            Module.TypeModule type,
            int ueCode
    ) {
        UniteEnseignement ue = new UniteEnseignement();
        ue.setCode(ueCode);

        Module updatedModule = new Module(
                matricule,
                nom,
                coefficient,
                volumeHoraire,
                type,
                ue
        );

        return moduleHelper.updateModule(matricule, updatedModule);
    }

    public boolean deleteModule(String matricule) {
        return moduleHelper.deleteModule(matricule);
    }
}
