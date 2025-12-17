package graphql;

import business.UniteEnseignementBusiness;
import business.ModuleBusiness;

import com.coxautodev.graphql.tools.GraphQLRootResolver;

import entities.UniteEnseignement;
import entities.Module;

import java.util.List;

public class QueryResolver implements GraphQLRootResolver {

    // Business helpers
    private UniteEnseignementBusiness ueHelper;
    private ModuleBusiness moduleHelper;

    // Constructor
    public QueryResolver() {
        ueHelper = new UniteEnseignementBusiness();
        moduleHelper = new ModuleBusiness();
    }


    public List<UniteEnseignement> allUEs() {
        return ueHelper.getListeUE();
    }

    public UniteEnseignement searchByCode(int code) {
        return ueHelper.getUEByCode(code);
    }


    public List<Module> getAllModules() {
        return moduleHelper.getAllModules();
    }

    public Module searchModuleByMatricule(String matricule) {
        return moduleHelper.getModuleByMatricule(matricule);
    }

    public List<Module> searchModulesByType(Module.TypeModule type) {
        return moduleHelper.getModulesByType(type);
    }
}
